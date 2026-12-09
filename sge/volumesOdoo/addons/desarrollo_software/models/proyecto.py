# -*- coding: utf-8 -*-

from odoo import models, fields, api


class proyecto(models.Model):
    _name = 'desarrollo_software.proyecto'
    _description = 'desarrollo_software.proyecto'

    nombre_proyecto = fields.Char()
    cliente = fields.Char()
    fecha_inicio = fields.Date()
    fecha_limite = fields.Date()

    tareas_id = fields.One2many(
        'desarrollo_software.tarea',
        'proyecto_id'
    )