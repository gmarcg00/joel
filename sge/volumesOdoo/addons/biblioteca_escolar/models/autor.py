# -*- coding: utf-8 -*-

from odoo import models, fields, api


class autor(models.Model):
     _name = 'biblioteca_escolar.autor'
     _description = 'biblioteca_escolar.autor'

     name = fields.Char()
     nacionalidad = fields.Char()

     libros_id = fields.One2many(
          'biblioteca_escolar.libro',
          'autor_id',
     )