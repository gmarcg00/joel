# -*- coding: utf-8 -*-

from odoo import models, fields, api


class libro(models.Model):
     _name = 'biblioteca_escolar.libro'
     _description = 'biblioteca_escolar.libro'

     titulo = fields.Char()
     isbn = fields.Char()
     genero = fields.Char()
     anio_publicacion = fields.Integer()

     autor_id = fields.Many2one(
          'biblioteca_escolar.autor',
     )

     ejemplares = fields.One2many(
          'biblioteca_escolar.ejemplar',
          'libro_id'
     )