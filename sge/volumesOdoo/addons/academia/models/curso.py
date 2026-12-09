# -*- coding: utf-8 -*-

from odoo import models, fields, api

class curso(models.Model):
    _name = 'academia.curso'
    _description = 'academia.curso'

    name = fields.Char()
    fecha_inico = fields.Datetime()
    fecha_fin = fields.Datetime()
    precio = fields.Float()
    activo = fields.Boolean()

    matriculas_id = fields.One2many(
        comodel_name ='academia.matricula',
        inverse_name = 'curso_id',
        string = 'matriculas'
    )